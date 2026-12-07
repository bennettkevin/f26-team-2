<#import "/shared/layout.ftlh" as l>
  <@l.page title="Error page" active="error=page">
    <h1>Error</h1>
    <p>${errorMessage!'An error occurred.'} </p>
    <a href="/customers/customer-dash">Back to dashboard</a>
  </@l.page>