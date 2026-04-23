Intelligence-Query-Engine

A queryable demographic intelligence API built with Spring Boot. Stores and exposes 2026 profiles enriched with gender, age, and nationality data. Supports advanced filtering, sorting, pagination, and natural language querying.

The /api/profiles/search endpoint uses a rule-based parser

It works by:

    Scanning the query string for gender keywords (male, female, men, women, etc.)
    Matching age group keywords (child, teenager, adult, senior) or the special keyword young (→ ages 16–24)
    Extracting numeric age constraints via regex patterns (above 30, under 25, between 20 and 40)
    Detecting country names after "from" or "in" and mapping them to ISO codes via a lookup table

If no recognisable tokens are found, the parser returns null and the endpoint responds with "Unable to interpret query".