# PNEditor (Petri Net editor)

## Original PNE

The original PNE can be downloaded from [www.pneditor.org](http://www.pneditor.org/)

This instance is the result of a student project by Joris Thaveau for teaching purpose.

It is a simplified Petri net editor that allows the editing of many PetriNet models.

## To use

1. Run org.pneditor.editor.Main as a Java application
2. Select the model used (the menu scans the org.pneditor.petrinet.adapters folder to build a list of available models and adapters). **initial**, **imta** and **MAPD_PETRI_GRP_6** are available. Places and transitions are displayed in different ways. 
3. Edit the PetriNet and fire transitions.

For our school project, we are using the **MAPD_PETRI_GRP_6** that we developped.

## Our model

- Our model is a simplified version of the original PNE model. It is located in the *src/org/pneditor/petrinet/models/MAPD_PETRI_GRP_6* folder. 
- Everything about our model is described in the **README.md** file located in the GitHub relative to this model. 

The retroengineering diagramm of our model is shown below : 

![class diagram](images/MAPD_PETRINET_GRP_6_diagramme_retro_ingenierie.png)

## Requirements

Please make sure to use Java 1.8 to run the application. The application may not work with other versions of Java. 

## Code license

[GNU GPL v3](http://www.gnu.org/licenses/gpl.html)


