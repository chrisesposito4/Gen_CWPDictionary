# Gen_CWPDictionary
This app create a CWP Dictionary from an abstract class diagram and a finite state model.

This was developed using Java 23 and so by default the version installed should be that. It's possble to compile it for earlier versions if needed.

The current version of this application expects the input files were created with draw_io and it's xml drawing file schema. An update for the Visual Paradigm UML Modeler is in work.

To run it on Windows, the 2 files needed are in the 'dist' folder. Double click the 'GenCWPDict.bat' file - that in turn runs the actual program, contained in GenCWP_Dictionary.jar.

The program expects 2 input files - an abstract class diagram and a finite state machine diagram. The path to each file can be selected by using the 'Browse' button next to the text field for each file. Once both of these have been selected, the default location and name for the to-be-generated dictionary file will be generated - the same directory as the class diagram and a file name of 'CWP_Dictionary.txt'. Adjust the path and file name as needed.

To generate the dictionary file, once the input and output paths / file names have been set, click the 'Generate' button. This will extract the variables, states, and expressions from the 2 input files and write them out for use by the BPMN modeling tool. The date, time and names of the 2 input files will also be included in the ouput file in the 'Info' section.

