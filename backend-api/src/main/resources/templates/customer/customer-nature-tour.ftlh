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
            <#if guideTour.getGuideTourReviews()?has_content>
                <ul class="list-group mb-3">
                    <#list guideTour.getGuideTourReviews() as review>
                        <li class="list-group-item">
                            <strong>${review.getCustomer().getFName()} ${review.getCustomer().getLName()}</strong>
                            <p>${review.getComment()}</p>
                            <small class="text-muted">Rating: ${review.getRating()} out of 5</small>
                        </li>
                    </#list>
                </ul>
            <#else>
                <p>No reviews yet.</p>
            </#if>

        <button type="button" class="btn btn-primary">Book Now</button>
      </div>

    </body>

    </html>
  </@l.page>