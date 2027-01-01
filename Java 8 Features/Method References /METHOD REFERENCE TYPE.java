// 2. Method Reference चे चार प्रकार
// Java मध्ये मुख्यतः चार प्रकारचे Method References आहेत.

// Method Reference चे प्रकार
// 1. Static Method Reference
// ClassName::method

// 2. Particular Object Method
// object::method

// 3. Arbitrary Object Method
// ClassName::method

// 4. Constructor Reference
// ClassName::new

/*
एखाद्या method ला call करण्यासाठी lambda expression लिहिण्याऐवजी त्या method चा reference देणे.
Method Reference साठी Java मध्ये :: operator वापरतात.
*/

/*
Particular Object	                                    Arbitrary Object
    t::id	                                        Ticket::id
   Specific object आधीच ठरलेला	                      Object argument म्हणून येतो
    Supplier<String>	                            Function<Ticket,String>
  for specific object                               for all general objects
*/