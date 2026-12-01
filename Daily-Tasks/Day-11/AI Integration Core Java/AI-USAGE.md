# AI-USAGE.md

## Purpose
Record AI assistance used while preparing the Day-11 Core Java exercise. AI output is a draft; the developer remains responsible for review, testing, licensing and integration.

## Usage entries

| # | Task | Prompt/assistance | Review performed | Outcome |
|---|---|---|---|---|
| 1 | Student POJO | Asked for a Java Student class; refined the request to require immutability, validation, defensive copying and value equality. | Checked encapsulation, null handling, collection mutability and equals/hashCode. | Kept the specific-prompt implementation. |
| 2 | Student service/repository | Asked for a small service over a repository abstraction. | Reviewed duplicate handling, null inputs, dependency injection, Optional usage and exception behaviour. | Kept StudentService and repository abstraction. |
| 3 | Hotel FR7/FR8 | Asked for Core Java examples to calculate tax-inclusive invoices and occupancy/ADR metrics. | Checked BigDecimal arithmetic, rounding, invalid counts, zero denominators and sample calculations. | Kept InvoiceCalculator and OccupancyReport; service integration remains pending. |
| 4 | Guest entity/repository | Asked for a small hotel guest profile entity and repository example. | Checked validation and avoided including identity-document fields in the sample. | Kept GuestProfile and repository adapter. |

## Tool transparency
These exercise files were drafted with ChatGPT assistance and compiled/run locally. The workbook specifically asks for a Copilot prompt-and-review exercise; this log does **not** claim GitHub Copilot was used. To complete that exact evidence requirement, run the vague and specific prompts in Copilot, generate a StudentService there, compare its output, and append the actual prompts, findings and accepted/rejected suggestions here.

## Responsible-use checklist
- [x] Do not paste secrets, credentials or guest personal/identity-document data into prompts.
- [x] Review generated code instead of accepting it blindly.
- [x] Compile and run the examples.
- [x] Record limitations and pending integration work.
- [ ] Verify generated-code licensing/policy requirements for the target repository.
- [ ] Attach actual Copilot prompt/review evidence requested by the workbook.
