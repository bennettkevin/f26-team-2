<#import "/shared/layout.ftlh" as l>
  <@l.page title="Customer Subscriptions" active="Subscriptions">

    <body>
      <p><a href="/customers/customer-dash">Back to dashboard</a></p>

      <div>
        <div>
          <h1>Customer Bookings</h1>
          <#if bookings?has_content>
            <ul>
              <#list bookings as booking>
                <li>${booking.tourName} - ${booking.tourDescription} - ${booking.tourCity}, ${booking.tourState}</li>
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