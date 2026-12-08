<#import "/shared/layout.ftlh" as l>
  <@l.page title="Customer Tour View" active="Customer-Tour-View">

    <body>
      <p><a href="/customers/customer-dash">Back to dashboard</a></p>

      <div>
        <div>
          <h1>${guideTour.tourName}</h1>
          <#if guideTour.getTourImage()?has_content>
                <img src="${guideTour.getTourImage()}" alt="${guideTour.getTourName()}" class="img-fluid mb-3" style="max-height: 300px;">
            </#if>
          <dl>
            <dt>Tour Description</dt>
            <dd>${guideTour.tourDescription}</dd>
            <dt>Guide</dt>
            <dd>${guideTour.guide.FName} ${guideTour.guide.LName}</dd>
            <dt>City</dt>
            <dd>${guideTour.tourCity}</dd>
            <dt>State</dt>
            <dd>${guideTour.tourState}</dd>
            <dt>Price</dt>
            <dd>Price: $${guideTour.tourPrice?string["0.00"]}</dd>
          </dl>
        </div>

        <h2>Timeslots</h2>
            <#if guideTour.getTimeslots()?has_content>
                <ul class="list-group mb-3">
                    <#list guideTour.getTimeslots() as slot>
                        <li class="list-group-item d-flex justify-content-between align-items-center">
                            ${slot.getStartTime().toString()?replace("T", " ")} – ${slot.getEndTime().toString()?replace("T", " ")}
                            <#if slot.getIsAvailable()>
                                <span class="badge badge-success">Available</span> 
                                <form action="/customers/${customer.id}/bookings" method="post" enctype="application/x-www-form-urlencoded">
                                    <input type="hidden" name="timeslotId" value="${slot.id}">
                                    <input type="hidden" name="guideTourId" value="${guideTour.id}">
                                    <input type="hidden" name="bookingTimeId" value="${slot.startTime}">
                                    <input type="hidden" name="guideId" value="${guideTour.guide.id}">
                                    <input type="hidden" name="timeslotId" value="${slot.id}">
                                    <button type="submit" class="btn btn-primary">Book Now</button>
                                </form>
                            <#else>
                                <span class="badge badge-secondary">Booked</span>
                            </#if>
                        </li>
                    </#list>
                </ul>
            <#else>
                <p>No timeslots yet.</p>
            </#if>

            <h2>Reviews</h2>
            <#if reviews?has_content>
                <ul class="list-group mb-3">
                    <#list reviews as review>
                        <li class="list-group-item">
                            <strong>${review.getCustomer().getFName()} ${review.getCustomer().getLName()}</strong>
                            <p>${review.getComments()}</p>
                            <#if review.getReplyText()?has_content>
                                <strong>Guide Reply:</strong>
                                <strong>${review.getGuide().getFName()} ${review.getGuide().getLName()} reply:</strong>
                            <p>${review.getReplyText()}</p>
                            </#if>
                        </li>
                    </#list>
                </ul>
            <#else>
                <p>No reviews yet.</p>
            </#if>

      </div>

    </body>

    </html>
  </@l.page>