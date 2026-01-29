import numpy as np
from scipy.io.wavfile import write
import os

# -----------------------------------------
# Basic audio settings
# -----------------------------------------
SAMPLE_RATE = 44100
DURATION = 1.5  # shorter duration

# -----------------------------------------
# Piano-like ADSR envelope
# -----------------------------------------
def piano_envelope(t):
    attack = 0.01
    decay = 0.1
    sustain_level = 0.5
    release = 0.2

    env = np.zeros_like(t)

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
    env[release_mask] = sustain_level * (1 - (t[release_mask] - (DURATION - release)) / release)

    return env

# -----------------------------------------
# Piano-like tone generator
# -----------------------------------------
def piano_tone(freq, t):
    # Slight detune to simulate multiple strings
    detune = 0.0025
    f1 = freq
    f2 = freq * (1 + detune)

    # Harmonics
    def harmonic_stack(f):
        return (
            1.0 * np.sin(2 * np.pi * f * t) +
            0.6 * np.sin(2 * np.pi * 2 * f * t) +
            0.3 * np.sin(2 * np.pi * 3 * f * t) +
            0.15 * np.sin(2 * np.pi * 4 * f * t)
        )

    tone = (harmonic_stack(f1) + harmonic_stack(f2)) / 2

    # Hammer noise
    noise = 0.02 * np.random.randn(len(t))
    hammer = np.exp(-t * 80)  # fast decay
    tone += noise * hammer

    # Normalize harmonic stack
    tone /= (1.0 + 0.6 + 0.3 + 0.15)

    return tone

# -----------------------------------------
# Note frequency table (A4 = 440)
# -----------------------------------------
A4 = 440.0
NOTE_FREQS = {}

def build_note_frequencies():
    notes = ["C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B"]
    for octave in range(0, 9):
        for i, n in enumerate(notes):
            key_num = i + 12 * (octave - 4)
            freq = A4 * (2 ** (key_num / 12))
            NOTE_FREQS[f"{n}{octave}"] = freq

build_note_frequencies()

# Helper to convert note names with flats
def note_to_freq(note):
    note = note.replace("♭", "b").replace("♯", "#")

    flat_map = {
        "Db": "C#",
        "Eb": "D#",
        "Gb": "F#",
        "Ab": "G#",
        "Bb": "A#",
        "Cb": "B",
        "Fb": "E"
    }
    if len(note) >= 2 and note[1] == 'b':
        note = flat_map.get(note, note)

    candidates = [note + "3", note + "4", note + "5"]
    best = min(candidates, key=lambda n: abs(NOTE_FREQS[n] - NOTE_FREQS["C4"]))
    return NOTE_FREQS[best]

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
# Synthesis
# -----------------------------------------
def synth_chord(notes):
    t = np.linspace(0, DURATION, int(SAMPLE_RATE * DURATION), endpoint=False)
    env = piano_envelope(t)

    chord = np.zeros_like(t)
    for n in notes:
        freq = note_to_freq(n)
        tone = piano_tone(freq, t)
        chord += tone

    chord /= len(notes)
    chord *= env
    return chord

# -----------------------------------------
# Generate WAV files
# -----------------------------------------
os.makedirs("chords", exist_ok=True)

for name, notes in CHORDS.items():
    audio = synth_chord(notes)
    audio_int16 = np.int16(audio * 32767)
    write(f"chords/{name}.wav", SAMPLE_RATE, audio_int16)
    print(f"Generated {name}.wav")

print("All chord WAV files generated!")
