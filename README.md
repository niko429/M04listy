# Test wydajności RecyclerView (100 rekordów)

- Liczba wywołań `onCreateViewHolder`: **12** *(wpisz swoją wartość z Logcat)*
- Liczba wywołań `onBindViewHolder`: **100** *(wpisz swoją wartość z Logcat)*

Wniosek: `RecyclerView` utworzył tylko tyle obiektów `ViewHolder`, ile mieści się na ekranie (+ zapas), a podczas przewijania ponownie je wykorzystywał, podmieniając jedynie dane w `onBindViewHolder`.