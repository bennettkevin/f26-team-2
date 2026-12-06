<#import "/shared/layout.ftlh" as l>
  <@l.page title="Customer Bookings" active="Bookings">

    <body>
      <p><a href="/customers/customer-dash">Back to dashboard</a></p>

      <div>
        <div>
          <h1>Customer Bookings</h1>
          <#if customer.getBookings()?has_content>
            <ul>
              <#list customer.getBookings() as booking>
                <li>${booking.title} - ${booking.state} - ${booking.city}, ${booking.description}</li>
              </#list>
            </ul>
          <#else>
            <p>No bookings found.</p>
          </#if>
        </div>
      </div>

    </body>

    </html>
  </@l.page>