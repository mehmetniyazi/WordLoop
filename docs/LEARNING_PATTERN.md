# The WordLoop learning pattern

WordLoop teaches every word **inside a sentence**, and groups words by **the week you added them**.
Each week is a *loop*: you meet the words during the week, and a week later the whole batch comes
back for a review, so nothing you added is left behind.

## 1. Capture (any time)

- Add a word by **typing it** or by **picking it from a screenshot** (on-device text recognition).
- Every word keeps a **sentence**: the one you found it in, or one you type. All practice uses it.
- The translation is filled in automatically (see *Translation* below). You can edit it.
- A word goes into the **current week** (Monday to Sunday) and starts at mastery level 0.

## 2. Daily session (about 5 minutes)

A session takes the words that are due today, in three stages. A word moves to the next stage
only after you get it right in the current one.

| Stage | Name | Exercise | What it trains |
| --- | --- | --- | --- |
| 1 | **Meet** | Flashcard. Front: the word, highlighted in its sentence. Back: translation and translated sentence. "Still learning" or "I know it". | Recognition |
| 2 | **Recall** | Fill the blank: the sentence with the word removed, 4 options from your own words. | Meaning in context |
| 3 | **Produce** | Type the missing word into the sentence (the first letter as a hint after one miss). | Active recall, spelling |

New words start at stage 1. Words being reviewed start at stage 2.

## 3. Mastery and spacing (Leitner boxes)

Every word has a mastery level from 0 to 5, shown as five dots.

| Level | Comes back after |
| --- | --- |
| 0 | Same session |
| 1 | 1 day |
| 2 | 3 days |
| 3 | 7 days |
| 4 | 14 days |
| 5 | 30 days (known) |

- A correct answer moves the word **up one level**.
- A wrong answer moves it **back to level 1**, and it comes back again later in the same session.
- "Known" in the word list means level 4 or higher.

## 4. Weekly review (the loop)

- **7 days after a week closes**, all of that week's words are bundled into a **Weekly review**.
  For example, words added Dec 7–13 unlock their review on Dec 20.
- The review mixes Recall and Produce exercises over **every** word of that week, including the ones
  you already know, and shows a recap: how many words, which ones are still weak.
- Results update each word's level. Then the week is marked **Reviewed** in the word list.
- A reminder notification goes out on the review day (default Sunday 19:00).

## 5. Motivation

- **Streak**: days in a row with at least one finished session.
- **XP**: 10 per new word learned, 5 per correct review, 50 for finishing a weekly review.
- **Daily goal**: 5, 10 or 20 words, set in Profile.

## Translation

Primary: **Google ML Kit on-device Translation**. Free, no API key, works offline after a one-time
language-model download, and the user's text never leaves the phone. Covers 50+ languages; it is
meant for short, casual text, which fits single words and sentences.

Fallback (optional, online): **MyMemory API**. Free, no key needed for low volume, useful for phrases
where on-device quality is weak. Check its current daily limit before relying on it.
