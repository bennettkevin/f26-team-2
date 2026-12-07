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
                <form action="/reviews" method="post" enctype="application/x-www-form-urlencoded">
                  <input type="hidden" name="customerId" value="${customer.id}">
                  <input type="hidden" name="guideId" value="${booking.guide.id}">
                  <input type="hidden" name="bookingId" value="${booking.id}">
                  <input type="text" name="comments" placeholder="Write a review">
                  <button type="submit">Submit Review</button>
                </form>
                <form action="/customers/${customer.id}/bookings/${booking.id}/delete" method="post" enctype="application/x-www-form-urlencoded">
                  <button type="submit">Delete Booking</button>
                </form>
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