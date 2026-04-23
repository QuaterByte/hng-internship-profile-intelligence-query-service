Intelligence-Query-Engine

A queryable demographic intelligence API built with Spring Boot. Stores and exposes 2026 profiles enriched with gender, age, and nationality data. Supports advanced filtering, sorting, pagination, and natural language querying.

The /api/profiles/search endpoint uses a rule-based parser

It works by:

    Scanning the query string for gender keywords (male, female, men, women, etc.)
    Matching age group keywords (child, teenager, adult, senior) or the special keyword young (→ ages 16–24)
    Extracting numeric age constraints via regex patterns (above 30, under 25, between 20 and 40)
    Detecting country names after "from" or "in" and mapping them to ISO codes via a lookup table

If no recognisable tokens are found, the parser returns null and the endpoint responds with "Unable to interpret query".


---

## Natural Language Parsing

### Approach
The parser uses rule-based keyword matching. The query string is lowercased and scanned for known keywords. No AI or LLMs are used.

### Supported Keywords and Mappings

**Gender:**
| Keyword | Maps To |
|---|---|
| `male` | gender = male |
| `female` | gender = female |

**Age Groups:**
| Keyword | Maps To |
|---|---|
| `child`, `children` | age_group = child |
| `teenager` | age_group = teenager |
| `adult` | age_group = adult |
| `senior` | age_group = senior |

**Special Age Ranges:**
| Keyword | Maps To |
|---|---|
| `young` | min_age = 16, max_age = 24 (not a stored age_group) |
| `above X` | min_age = X (e.g. "above 30" → min_age = 30) |

**Countries (partial list):**
| Keyword | Maps To |
|---|---|
| `nigeria` | country_id = NG |
| `kenya` | country_id = KE |
| `ghana` | country_id = GH |
| `angola` | country_id = AO |
| `benin` | country_id = BJ |
| `cameroon` | country_id = CM |
| `senegal` | country_id = SN |
| `ethiopia` | country_id = ET |
| `tanzania` | country_id = TZ |
| `uganda` | country_id = UG |
| `south africa` | country_id = ZA |
| `ivory coast` | country_id = CI |
| `mozambique` | country_id = MZ |
| `niger` | country_id = NE |
| `mali` | country_id = ML |
| `togo` | country_id = TG |
| `guinea` | country_id = GN |
| `zambia` | country_id = ZM |
| `zimbabwe` | country_id = ZW |
| `burkina faso` | country_id = BF |

### Example Query Mappings
| Query | Parsed Filters |
|---|---|
| `young males from nigeria` | gender=male, min_age=16, max_age=24, country_id=NG |
| `females above 30` | gender=female, min_age=30 |
| `adult males from kenya` | gender=male, age_group=adult, country_id=KE |
| `teenagers` | age_group=teenager |
| `senior females` | gender=female, age_group=senior |
| `people from angola` | country_id=AO |

### How the Logic Works
1. Query is lowercased and trimmed
2. Gender keywords are checked first
3. Age group keywords are checked next
4. `young` is checked and sets a min/max age range (16-24) independently of age_group
5. `above X` pattern is matched using regex to extract a minimum age
6. Country name keywords are checked against a lookup map
7. If none of the above produce any filter, the query is considered uninterpretable and returns an error

### Error Response for Uninterpretable Queries
```json
{
  "status": "error",
  "message": "Unable to interpret query"
}
```

---
