कोणता Set कधी वापरायचा?

1. HashSet: जर आपल्याला कोणत्याही प्रकारचा Ordering नको असेल आणि फक्त Duplicate Elements टाळायचे असतील, तर HashSet वापरा. तिन्हीपैकी सामान्यतः हा सर्वात Fast आहे.

2. LinkedHashSet: जर Elements ज्या क्रमाने पहिल्यांदा Insert केले आहेत, तोच क्रम Maintain करायचा असेल, तर LinkedHashSet वापरा.

3. TreeSet: जर Elements नेहमी Sorted Order मध्ये पाहिजेत किंवा first(), last(), ceiling() यांसारख्या Range आणि Navigation Operations ची गरज असेल, तर TreeSet वापरा.
   Quick Comparison
   Requirement Best Choice
   फक्त Duplicate Elements टाळायचे आहेत HashSet
   Insertion Order Maintain करायचा आहे LinkedHashSet
   नेहमी Sorted Order पाहिजे TreeSet
   Smallest / Largest Element शोधायचा आहे TreeSet
   Range Queries करायच्या आहेत TreeSet

TreeSet वापरण्याची किंमत (Trade-off)
