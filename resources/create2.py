# vibecoded

import os
import numpy as np
from scipy.io.wavfile import write

# -----------------------------------------
# Basic audio settings
# -----------------------------------------
SAMPLE_RATE = 44100
DURATION = 1.5  # seconds

# -----------------------------------------
# Piano-like ADSR envelope
# -----------------------------------------
def piano_envelope(t: np.ndarray) -> np.ndarray:
    attack = 0.01
    decay = 0.10
    sustain_level = 0.50
    release = 0.20

    env = np.zeros_like(t, dtype=np.float64)

    # Attack
    attack_mask = t < attack
    env[attack_mask] = t[attack_mask] / attack

    # Decay
    decay_mask = (t >= attack) & (t < attack + decay)
    env[decay_mask] = 1 - (1 - sustain_level) * ((t[decay_mask] - attack) / decay)

    # Sustain
    sustain_mask = (t >= attack + decay) & (t < DURATION - release)
    env[sustain_mask] = sustain_level

    # Release
    release_mask = t >= (DURATION - release)
    env[release_mask] = sustain_level * (
        1 - (t[release_mask] - (DURATION - release)) / release
    )

    return env

# -----------------------------------------
# Piano-like tone generator
# -----------------------------------------
def piano_tone(freq: float, t: np.ndarray) -> np.ndarray:
    detune = 0.0025
    f1 = freq
    f2 = freq * (1 + detune)

    def harmonic_stack(f: float) -> np.ndarray:
        return (
            1.00 * np.sin(2 * np.pi * f * t) +
            0.60 * np.sin(2 * np.pi * 2 * f * t) +
            0.30 * np.sin(2 * np.pi * 3 * f * t) +
            0.15 * np.sin(2 * np.pi * 4 * f * t)
        )

    tone = (harmonic_stack(f1) + harmonic_stack(f2)) / 2.0

    # Hammer noise
    noise = 0.02 * np.random.randn(len(t))
    hammer = np.exp(-t * 80)  # fast decay
    tone += noise * hammer

    # Normalize approximate harmonic amplitude
    tone /= (1.00 + 0.60 + 0.30 + 0.15)

    return tone

# -----------------------------------------
# Pitch utilities (A4 = 440 Hz)
# -----------------------------------------
A4 = 440.0

PITCH_CLASS = {
    "C": 0, "C#": 1,
    "D": 2, "D#": 3,
    "E": 4,
    "F": 5, "F#": 6,
    "G": 7, "G#": 8,
    "A": 9, "A#": 10,
    "B": 11
}

ENHARMONIC_MAP = {
    # flats -> sharps
    "Db": "C#",
    "Eb": "D#",
    "Gb": "F#",
    "Ab": "G#",
    "Bb": "A#",
    "Cb": "B",
    "Fb": "E",
    # “weird” sharps / spellings used in some chord formulas
    "B#": "C",
    "E#": "F",
    # double-sharp used in your CHORDS (Fx = F## = G)
    "Fx": "G",
}

def normalize_note_name(note: str) -> str:
    note = note.replace("♭", "b").replace("♯", "#").strip()
    return ENHARMONIC_MAP.get(note, note)

def note_to_pitch_class(note: str) -> int:
    note = normalize_note_name(note)
    if note not in PITCH_CLASS:
        raise KeyError(
            f"Unknown note name '{note}'. Supported: {sorted(PITCH_CLASS.keys())} "
            f"(plus enharmonics like Eb/Bb/Db, and B#/E#/Fx via mapping)."
        )
    return PITCH_CLASS[note]

def midi_to_freq(midi_note: int) -> float:
    # MIDI 69 = A4 = 440
    return A4 * (2 ** ((midi_note - 69) / 12))

def chord_notes_to_root_position_midis(notes: list[str], root_octave: int = 3) -> list[int]:
    """
    Force root position voicing:
    - Root (notes[0]) is the lowest note, placed in root_octave.
    - Every other chord tone is placed at the nearest pitch >= root,
      strictly above the root (no unison), and non-decreasing (stacked).
    """
    if not notes:
        raise ValueError("Chord note list is empty.")

    root_pc = note_to_pitch_class(notes[0])

    # MIDI numbering: C4=60 => C(octave)=12*(octave+1)
    root_midi = 12 * (root_octave + 1) + root_pc

    midis = [root_midi]

    for n in notes[1:]:
        pc = note_to_pitch_class(n)
        m = root_midi

        # climb until pitch class matches
        while (m % 12) != pc:
            m += 1

        # ensure strictly above the root
        if m == root_midi:
            m += 12

        # keep chord tones stacked upward
        while m < midis[-1]:
            m += 12

        midis.append(m)

    return midis

# -----------------------------------------
# Chord definitions
# -----------------------------------------
CHORDS = {
    "cmaj": ["C", "E", "G"],
    "cmin": ["C", "Eb", "G"],
    "cdim": ["C", "Eb", "Gb"],
    "caug": ["C", "E", "G#"],
    "c7": ["C", "E", "G", "Bb"],
    "cmaj7": ["C", "E", "G", "B"],
    "cm7": ["C", "Eb", "G", "Bb"],
    "co7": ["C", "Eb", "Gb", "Bb"],
    "cdim7": ["C", "Eb", "Gb", "A"],

    "dmaj": ["D", "F#", "A"],
    "dmin": ["D", "F", "A"],
    "ddim": ["D", "F", "Ab"],
    "daug": ["D", "F#", "A#"],
    "d7": ["D", "F#", "A", "C"],
    "dmaj7": ["D", "F#", "A", "C#"],
    "dm7": ["D", "F", "A", "C"],
    "do7": ["D", "F", "Ab", "C"],
    "ddim7": ["D", "F", "Ab", "B"],

    "emaj": ["E", "G#", "B"],
    "emin": ["E", "G", "B"],
    "edim": ["E", "G", "Bb"],
    "eaug": ["E", "G#", "B#"],
    "e7": ["E", "G#", "B", "D"],
    "emaj7": ["E", "G#", "B", "D#"],
    "em7": ["E", "G", "B", "D"],
    "eo7": ["E", "G", "Bb", "D"],
    "edim7": ["E", "G", "Bb", "Db"],

    "fmaj": ["F", "A", "C"],
    "fmin": ["F", "Ab", "C"],
    "fdim": ["F", "Ab", "Cb"],
    "faug": ["F", "A", "C#"],
    "f7": ["F", "A", "C", "Eb"],
    "fmaj7": ["F", "A", "C", "E"],
    "fm7": ["F", "Ab", "C", "Eb"],
    "fo7": ["F", "Ab", "Cb", "Eb"],
    "fdim7": ["F", "Ab", "Cb", "D"],

    "gmaj": ["G", "B", "D"],
    "gmin": ["G", "Bb", "D"],
    "gdim": ["G", "Bb", "Db"],
    "gaug": ["G", "B", "D#"],
    "g7": ["G", "B", "D", "F"],
    "gmaj7": ["G", "B", "D", "F#"],
    "gm7": ["G", "Bb", "D", "F"],
    "go7": ["G", "Bb", "Db", "F"],
    "gdim7": ["G", "Bb", "Db", "E"],

    "amaj": ["A", "C#", "E"],
    "amin": ["A", "C", "E"],
    "adim": ["A", "C", "Eb"],
    "aaug": ["A", "C#", "E#"],
    "a7": ["A", "C#", "E", "G"],
    "amaj7": ["A", "C#", "E", "G#"],
    "am7": ["A", "C", "E", "G"],
    "ao7": ["A", "C", "Eb", "G"],
    "adim7": ["A", "C", "Eb", "F#"],

    "bmaj": ["B", "D#", "F#"],
    "bmin": ["B", "D", "F#"],
    "bdim": ["B", "D", "F"],
    "baug": ["B", "D#", "Fx"],
    "b7": ["B", "D#", "F#", "A"],
    "bmaj7": ["B", "D#", "F#", "A#"],
    "bm7": ["B", "D", "F#", "A"],
    "bo7": ["B", "D", "F", "A"],
    "bdim7": ["B", "D", "F", "Ab"],

    "ebmaj": ["Eb", "G", "Bb"],
    "eb7": ["Eb", "G", "Bb", "Db"],
    "ebmaj7": ["Eb", "G", "Bb", "D"],

    "bbmaj": ["Bb", "D", "F"],
    "bb7": ["Bb", "D", "F", "Ab"],
    "bbmaj7": ["Bb", "D", "F", "A"],

    "abmaj": ["Ab", "C", "Eb"],
    "ab7": ["Ab", "C", "Eb", "Gb"],
    "abmaj7": ["Ab", "C", "Eb", "G"],

    "fsmin": ["F#", "A", "C#"],
    "fsm7": ["F#", "A", "C#", "E"],
    "fsdim7": ["F#", "A", "C", "Eb"],

    "gsmin": ["G#", "B", "D#"],
    "gsm7": ["G#", "B", "D#", "F#"],
    "gsdim7": ["G#", "B", "D", "F"],
}

# -----------------------------------------
# Synthesis (root position)
# -----------------------------------------
def synth_chord_root_position(notes: list[str], root_octave: int = 3) -> np.ndarray:
    t = np.linspace(0, DURATION, int(SAMPLE_RATE * DURATION), endpoint=False)
    env = piano_envelope(t)

    midis = chord_notes_to_root_position_midis(notes, root_octave=root_octave)
    freqs = [midi_to_freq(m) for m in midis]

    chord = np.zeros_like(t, dtype=np.float64)
    for f in freqs:
        chord += piano_tone(f, t)

    chord /= max(1, len(freqs))
    chord *= env

    # prevent clipping
    peak = np.max(np.abs(chord))
    if peak > 1.0:
        chord /= peak

    return chord

# -----------------------------------------
# Generate WAV files (writes next to this script, logs failures)
# -----------------------------------------
def main() -> None:
    # Output folder next to this .py file (or CWD if running in a context without __file__)
    base_dir = os.path.dirname(os.path.abspath(__file__)) if "__file__" in globals() else os.getcwd()
    out_dir = os.path.join(base_dir, "chords")
    os.makedirs(out_dir, exist_ok=True)

    print("CWD:", os.getcwd())
    print("Writing to:", out_dir)
    print(f"A4 sanity check: {midi_to_freq(69):.6f} Hz")

    failures = 0
    for name, notes in CHORDS.items():
        try:
            audio = synth_chord_root_position(notes, root_octave=3)  # change root_octave if desired
            audio_int16 = np.int16(np.clip(audio, -1.0, 1.0) * 32767)
            out_path = os.path.join(out_dir, f"{name}.wav")
            write(out_path, SAMPLE_RATE, audio_int16)
            print(f"Generated {name}.wav -> {out_path}")
        except Exception as e:
            failures += 1
            print(f"FAILED {name}: {notes} -> {type(e).__name__}: {e}")

    print(f"Done. Failures: {failures} / {len(CHORDS)}")

if __name__ == "__main__":
    main()
