             Method call
                 │
                 ▼
            Exact Match?
                 │
              No ↓
                 ▼
            Widening?
                 │
              No ↓
                 ▼
            Boxing?
                 │
              No ↓
                 ▼
             Varargs? (int... x)

void show(int x) { }       // Exact
void show(long x) { }      // Widening
void show(Integer x) { }   // Boxing
void show(int... x) { }    // Varargs