<#import "/shared/layout.ftlh" as l>
  <@l.page title="Customer Tour View" active="Customer-Tour-View">

    <body>
      <p><a href="/customers/customer-dash">Back to dashboard</a></p>

      <div>
        <div>
          <h1>${guideTour.tourName}</h1>
          <dl>
            <dt>Tour Description</dt>
            <dd>${guideTour.tourDescription}</dd>
            <dt>City</dt>
            <dd>${guideTour.tourCity}</dd>
            <dt>State</dt>
            <dd>${guideTour.tourState}</dd>
            </dd>
          </dl>
        </div>
        <button type="button" class="btn btn-primary">Book Now</button>
      </div>

    </body>

    </html>
  </@l.page>