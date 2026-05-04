@echo If your Wireless Toolkit is not installed in C:\WTK21 then you will need
@echo to edit this script in order for it to run properly.
java -Dkvem.home=C:\WTK21 -classpath .;..\..\..\wtklib\kvem.jar;..\..\..\wtklib\kenv.zip WMABridgeAPIExample
