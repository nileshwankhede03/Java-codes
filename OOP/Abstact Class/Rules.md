Abstract Class चे नियम
नियम (Rule) माहिती (Detail)
कशी Declare करतात? Class च्या आधी abstract Keyword लिहून
Direct Object तयार करता येतो का? नाही, कधीच नाही
Abstract Methods असणे आवश्यक आहे का? नाही, Zero किंवा अधिक Abstract Methods असू शकतात
Constructor लिहू शकतो का? हो, पण तो Subclass चा Object तयार होताना Execute होतो

2. Abstract Methods: Method Signature पण Body नाही
   Abstract Method म्हणजे अशी Method जिची फक्त Declaration (Signature) असते, पण तिचे Implementation म्हणजेच Body नसते.

Abstract Method च्या शेवटी Semicolon (;) असतो.

Abstract Method फक्त खालील ठिकाणी असू शकते:

- Abstract Class मध्ये.
- Interface मध्ये.
  जर एखादी Concrete Subclass Abstract Class ला extends करत असेल, तर तिला Inherit झालेल्या सर्व Abstract Methods Override करून Implement कराव्या लागतात.

जर एखादी Method Implement केली नाही, तर त्या Child Class ला सुद्धा abstract Declare करावे लागते.


Abstract Method चे Access Modifiers
Interface मधील Methods आपोआप public असतात.

पण Abstract Class मधील Abstract Methods साठी आपण वेगवेगळे Non-Private Access Modifiers वापरू शकतो:
- public
- protected
- Default (Package-private)