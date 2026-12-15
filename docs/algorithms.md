# Algorithm contracts and examples

## Palindrome

Purpose: compare a string symmetrically. testPalindrome first converts it to an int[] of Unicode code points. While the remaining index span exceeds 1024 it checks outer pairs iteratively; it then recurses over the bounded remainder. It does not recursively process all 100,000 characters of the large-input regression.

Examples: radar -> true; hello -> false; an empty string -> true; null -> false; supplementary-code-point palindrome -> true. Case matters: Aa -> false. Unicode code points are not grapheme clusters; normalization/case folding is not performed.

The actual main includes these lines:

```text
"radar" is a palindrome.
"hello" is NOT a palindrome.
```

Time O(n) including code-point conversion, auxiliary storage O(n), recursion bounded to about 513 frames. The 31 normal assertions include ordinary/empty cases; focused modes null, large and unicode exercise the corrected boundaries.

## Word-frequency analysis

Purpose: read one line and produce deterministic sorted counts. NFC normalization precedes Locale.ROOT lowercasing. Characters other than Unicode letters/marks become separators; TreeMap orders output. This avoids dependence on the machine's Turkish/default locale. Numbers are separators, not counted tokens. EOF prints No input supplied. and returns.

Representative command:

```sh
printf 'red,blue red\n' | java -cp build Exercise4_WordFrequency
```

Actual formatted count lines:

```text
blue            : 1
red             : 2
```

The program also prints an input prompt, Word Frequencies: heading and separator. café CAFÉ produces café = 2. The five console scenarios cover punctuation, Unicode, blank, EOF and Turkish default locale. NFC does not make all language-specific word boundaries or case mappings equivalent.

For input length n, w tokens and u unique words, map work is O(w log u) comparisons, plus input transformation and output. Comparisons themselves depend on word length. Auxiliary storage is O(n + u), including transformed text and keys; exact string lengths matter.

## Generic maximum

Purpose: select the largest of three values without narrowing them to one concrete type. T extends Comparable<? super T> accepts a subtype whose comparable contract is defined by a supertype. This preserves compile-time compatibility without unchecked casts. All three arguments are explicitly non-null; null in any position throws NullPointerException. Equal values use the implementation's existing comparison order.

Actual example output:

```text
Maximum of 3, 4, 5 is 5
Maximum of 6.6, 8.8, 7.7 is 8.8
Maximum of pear, apple, orange is pear
```

Two compareTo calls: O(1) only when each comparison is constant time; auxiliary space O(1). Tests include ordinary values/ties, one supertype-Comparable scenario and three explicit null-position checks. Floating-point ordering follows Double.compareTo rather than an invented NaN policy.

## Linked-list middle

Purpose: find a middle without first measuring list length. slow advances one node while fast advances two. Empty -> null, singleton -> its node, even length -> the second middle. After each advance slow == fast detects a cycle and throws IllegalArgumentException. Node is a separate source file; no ownership or concurrent-mutation guarantee is implied.

```mermaid
flowchart TB
    subgraph Initial["Iteration 0"]
        direction LR
        A["1: slow + fast"] --> B["2"] --> C["3"] --> D["4"] --> E["5"]
    end
    subgraph First["Iteration 1"]
        direction LR
        F["1"] --> G["2: slow"] --> H["3: fast"] --> I["4"] --> K["5"]
    end
    subgraph Second["Iteration 2; stop"]
        direction LR
        L["1"] --> M["2"] --> N["3: slow / result"] --> O["4"] --> P["5: fast"]
    end
    Initial ~~~ First
    First ~~~ Second
```

Descriptions: on five nodes the pointer positions are (1,1), (2,3), (3,5); fast.next is then null. On four nodes slow reaches 3 as fast becomes null, so the result is the second middle. O(n) time, O(1) auxiliary space. Normal tests cover lengths 1–20 and null; a focused cycle mode checks rejection.

The diagram was checked against traversal logic; local light/dark exports have been rendered and inspected; GitHub-native rendering remains unverified. No benchmark, full grapheme equivalence or unbounded recursion claim is made.
