समजा एका College मध्ये 500 Students आहेत.

- प्रत्येक Student चा स्वतःचा rollNumber असतो.
- पण त्या सर्व Students साठी collegeName एकच असते.
  म्हणजे:
  Student Object rollNumber collegeName
  Student 1 101 ABC College
  Student 2 102 ABC College
  Student 3 103 ABC College

इथे rollNumber हा प्रत्येक object साठी वेगळा आहे, तर collegeName सर्वांसाठी समान आहे.

अशा वेळी rollNumber ला Instance Variable आणि collegeName ला Static Variable बनवू शकतो.

लक्षात ठेवा:

- Instance म्हणजे प्रत्येक object साठी स्वतंत्र.
- Static म्हणजे संपूर्ण class साठी shared.
