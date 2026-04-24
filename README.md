# Database-Project
Project for my database systems class. Involves querying from an sql database via xml and the program runs on java.

Assignment Details:

Project1
CS 331 – Database Systems
Decision Support System for Washington’s Water Treatment Facilities
Problem Description
Every year, the local government of a Washington area develops environmental protection programs
that set the standards about water and air quality. Often, the government has to decide about investing
in building water treatment facilities to comply with these protection programs, etc. The process of
developing an environmental protection program and making decisions takes a lot of time, as the local
government has to identify the following: possible sources of pollution; water quality conditions; the
need for new water and wastewater treatment facilities, and estimate corresponding investment,
operations, and maintenance costs; lowest cost strategies for meeting requirements for water supply
and wastewater treatment specified by water quality standards; technical options for improvements;
etc.
We want to build a decision support system to help the local government in the process of making a
decision. The system is built based on a database that keeps detailed information about the following:
water sources available and corresponding quality, investment options available and corresponding
costs, operation and maintenance costs at a facility, growth rate of the industrial sector, predefined
standards about the maximum level of effluents in water, etc.
Database Design
Below are the main entity types of this database. For each entity type, we provide some of the
corresponding attributes.
1. Water Treatment Facility: The main attributes are name, address, name and telephone number of
the contact person, quantity of water it treats per month, list of the type of treatments performed, etc.
2. Water Source: The main attributes are identification number, location, current water quality and
quantity, etc.
For water quality, you can make the following assumption: quality is specified by an integer value from
1 to 10 (with 1 meaning low quality and 10 meaning very high quality).
3. Investment: The main attributes are identification number, capital costs, operating costs,
maintenance costs, estimated percent improvement on water quality because of this investment, etc.
4. Business: The main attributes are identification number, name, address, name of the contact person,
starting date, average water consumption per month, average waste water generated per month, etc.
There are two main types of businesses we identify: industrial and agricultural businesses.
5. Treatment: The main attributes are treatment number, treatment name, description, etc.
6. Regulation: The main attributes are identification number, name, approval date, description, etc.
Note the following:
(a) Water sources need frequent treatment. Every time the water is treated, the following
information is recorded: date, quantity, description, etc.
(b) A regulation proposes a number of water treatments to be performed.
Tasks
You will design the database, populate it with fictitious data, and build a Java program that performs
several queries against the database (Java is preferred but you can use another language if you want to).
Complete the following tasks:
1. Create an ER diagram of the database schema to support the above problem scenario (no need
to use a professional drawing tool – you can draw it by hand on a sheet of paper). Take a
picture of the diagram and name it ER.jpg. The ER diagram should encode all entity types,
relationship types, attributes, etc. Use appropriate drawing standards as we learned in chapter
3 (look at Fig 3.14 on page 83 of textbook)
2. Create a file named Project1Database.sql. In this file you should have SQL code that creates the
Project1Database schema with all the tables, relationships, constraints, etc. (CREATE TABLE and,
if needed, ALTER TABLE statements). In addition, use INSERT statements to insert some dummy
data in all tables (minimum 5 rows per table). For the Treatment table, you can use the
following treatments for data (lookup appropriate description for each on the web):
Filtration
Desalinization
Chlorination
Boiling
Disinfection
When Project1Database.sql is executed, the Project1Database database should be correctly
created and populated with dummy data (similar to the company.sql script that you were given
earlier in the quarter and that contains both CREATE TABLE, ALTER TABLE, and INSERT
statements– follow how it is done as an example).
3. Create a Java program (or using another language of your choice). Name the project
Project1Client. This application can be a console application that writes to the terminal
(standard output). No need to have any UI widgets like buttons, TextBoxes, etc.
Project1Client should have an XML configuration file named configuration.xml. This file contains
startup configuration data that your application needs. At a minimum, it must contain XML
elements with data to help you establish a connection to the database. The XML should look
like this:
When your application starts, your code reads the XML configuration and use XPath to search
for the values of dbName, user, and password. You then use this data to create a connection
string and establish a connection to the database. In other words, you should not hardcode in
your application a string like
"jdbc:mysql://localhost/project1database?user=root&password=manager"
Instead, you should dynamically create it after you get the db name, user, and password from
XML.
NOTE: In a production application, information such as the db name, user, and password are
usually encrypted in the XML file and the application decrypts this data before using it. But it is
OK to have them in clear text for this project.
In addition to the <db>…</db> element, you can use the configuration.xml file to save any
configuration your application may need (simply add additional elements as children of
<configuration> and at the same level as <db>.
4. Your application should have the following queries:
a. List all treatment facilities, and for each, the list of treatments each can perform.
b. For a given treatment, list the facilities that can perform the treatment.
c. Display the total water consumption per month by all businesses.
d. Display the total waste water generated per month by all businesses.
e. Display the average water consumption for all industrial businesses.
f. Display the average waste water generated per month for all agricultural businesses.
g. List water sources with qualities less than some value.
h. List treatments information that was done to a given water source.
i. List the treatments that need to be done for a given regulation.
j. Insert 2 new treatments.
k. Insert a new regulation that requires the above 2 new treatments to be performed.
l. Update the database to make one treatment facility perform the above 2 treatments.
m. Display the total amount of water treated between two dates.
You can run the queries in one of two ways:
• Save all queries in the configuration.xml file under an element named <queries>. At
startup, the application reads all the queries (using XPath) and run them one after
another.
• Have the application run in a loop and continuously asks for a query. The user enters a
query number (a to m), and your application executes the query. For example, your
application prints:
Enter the query to execute:
And the user enters d and press the enter key.
Enter the query to execute: d
Your application executes query d, then prints the orange prompt again asking for
another query. If the user types exit, you exit the application.
What to submit
1. Create a folder named firstName_lastName_project1 (example: john_smith_project1).
2. Put the following inside the above folder:
a. ER.jpg
b. Project1Database.sql
c. Project1Client project folder and all files in it (source code, configuration.xml, etc.)
3. Zip the folder to generate file john_smith_project1.zip.
4. Upload john_smith_project1.zip to Canvas
Reference
Krejcik, J. and Vanecek, S., “Application of DSS for Development of Accession Strategies in the Water Sector in
Czech Republic.” Decision Support Systems, International Workshop 6 April 2000.
