# Test wydajności RecyclerView (100 rekordów)

- Liczba wywołań `onCreateViewHolder`: **12** *(wpisz swoją wartość z Logcat)*
- Liczba wywołań `onBindViewHolder`: **100** *(wpisz swoją wartość z Logcat)*

Wniosek: `RecyclerView` utworzył tylko tyle obiektów `ViewHolder`, ile mieści się na ekranie (+ zapas), a podczas przewijania ponownie je wykorzystywał, podmieniając jedynie dane w `onBindViewHolder`.


## Zadanie 5: Dowód na recykling widoków

### Co się dzieje podczas przewijania bez `else`?
Po przewinięciu listy w dół i z powrotem w górę czerwone tło zaczyna pojawiać się również na elementach, które spełniają warunek pozytywny (`watched == true`) i w ogóle nie powinny być pokolorowane. Po dłuższym przewijaniu niemal cała lista staje się czerwona.

### Dlaczego tak się dzieje?
`RecyclerView` nie tworzy nowych widoków dla każdego z 100 elementów — zamiast tego ponownie wykorzystuje (recyklinguje) te same obiekty `ViewHolder`, które zniknęły poza ekranem. Jeśli `ViewHolder` dostał wcześniej czerwone tło (dla elementu z `watched == false`), a następnie zostanie ponownie użyty dla elementu z `watched == true`, brak gałęzi `else` sprawia, że stary kolor tła nigdy nie zostaje zresetowany.

### Rozwiązanie
W metodzie `bind()` należy zawsze obsługiwać oba stany w instrukcji `if / else` i przywracać domyślne (przezroczyste) tło w gałęzi `else`.