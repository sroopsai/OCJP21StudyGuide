# OCP Java 21 Study Guide — Personal Notes & Practice

Practical, interview-focused study companion for the **OCP Java SE 21 Study Guide**.

## Per-Chapter Workflow

For each chapter provided, generate the following:

1. **Notes** — `notes/chXX-<topic>.html`
   - Beautiful, colorful standalone HTML page (gradient hero, sticky sidebar TOC, dark/light toggle, Java syntax highlighting, copy-code buttons, `DOES NOT COMPILE` / `EXCEPTION` badges, styled tables, callout boxes)
   - Simple, comprehensive, and concise summary
   - Textbook code blocks preserved verbatim
   - Practical / interview-relevant takeaways

2. **Interactive Quiz** — `quizzes/chXX-<topic>-quiz.html`
   - Standalone HTML page (open directly in a browser or IDE preview)
   - **15 questions** per chapter
   - **Easy to very easy**, focused on concepts and interview relevance (no compiler-trick trivia)
   - Instant feedback, short explanations, score tracker, and retry button

3. **Coding Practice** — `src/chXX/` (and summarized in the chapter notes)
   - **6 small tasks** per chapter covering most of the chapter's syntax
   - Runnable starter `.java` files for IntelliJ

## Folder Structure

```text
OCJP21StudyGuide/
├── notes/      # Colorful standalone HTML chapter notes (chXX-<topic>.html)
├── quizzes/    # Standalone interactive HTML quizzes (chXX-<topic>-quiz.html)
├── src/        # Hands-on Java coding tasks (chXX/)
└── README.md
```
