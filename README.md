## Title
> LocalGuide

## Team Members
> Kevin Bennett

> Justice Tolentino

## Description
LocalGuide is a platform designed to help travelers and new residents to an area find local guides who can show them places that fit their interests, with the knowledge of a local. This system supports customers seeking to find guides for local entertainment/history. It will also support providers looking to show new people around their area, and guide them on different activities that are available, and the history of that area. LocalGuide will take away the needless fluff of google searches and place customers directly in contact with providers that fit their interests and needs.

## App Functions
1. Customer:
    1. Create/modify customer profile - LocalGuide will create a unique user profile for every new user after they provide an available username and password. This user profile will include not only their name, but also their age, what areas they are interested in exploring, and what their interests are. These categories can be modified by taking the user's input to replace the initial values assigned to those variables.
    2. View available services - The user will have two ways to utilize and search for available services. After inputing their location, The activities and locations that providers are offering guidance on will be displayed, and the user can utilize a search bar feature to look for their desired destination. If what they are looking for is not offered, they can make a forum post to recruit a guide that would be willing to take up their request.
    3. Subscribe to available services - Users will be able to subscribe to specific guides, locations or activites to keep informed on what new services their chosen guides are providing, or news on upcoming events or developments related to the activities and locations they are interested in.
    4. Users will be able to write reviews specifically for guides that offer their services on LocalGuide. The reviews will be tied to the guide's profile for other users to see.

2. Provider:
    1. Create/modify/remove provider profile - Register as a provider, express details about the accomodations they provide, and present a list of sites they tour around.
    2. Create services - Publish guide dates and time slots.
    3. View customer statistics -  View cancelation rate, and statistics on which type of tours are booked more frequently.
    4. Reply to reviews - Respond to feedback from customers.

# Imlementation and Organization Summary

We use freemarker templates for our frontend, and Spring-boot is the backend. Using MVC with spring-boots layered architecture (repository-service-controller) is how data is retrieved from the hosted neon database, and presented to users in the app. As we are using server side rendering everything goes in the backend-api folder. Once you step into the project "./backend-api/src/main/java/com/example/LocalGuide" you will be greeted by the controller, dto, entity, mvc, repository, service subdirectories. These each house there respective piece, mvc contains the controllers for the front end display, and data retrieval, entity contains the implemented entities for database schema, and dto contains a few data transfer objects used during implementation. There is also a resources subdirectoy, this contains our freemarker templates separated by user type. Also, contains a small css file in the static directory. If you would like to view the high-fidelity prototype it is from root in the high-fidelity-prototype subdirectory. Documentation related to LocalGuide can be found in the /docs subdirectory. This holds our UML, SRS, and TestingPlan for presentation.