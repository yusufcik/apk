const initial = [

    {
        name: "sample_photo_01.jpg",
        type: "Rasm namunasi",
        value: "Sun’iy fayl nomi"
    },

    {
        name: "Toshkent (demo)",
        type: "Joylashuv namunasi",
        value: "Shartli koordinata"
    },

    {
        name: "Ali Demo",
        type: "Kontakt namunasi",
        value: "+998 00 000 00 00"
    }

];

function render(items) {

    document.getElementById("count").textContent =
        items.length;

    document.getElementById("rows").innerHTML =
        items.map(x => `

            <tr>

                <td>
                    <b>${x.name}</b>
                </td>

                <td>
                    ${x.type}
                </td>

                <td>
                    ${x.value}
                </td>

                <td>
                    <span class="status">
                        NAMUNA
                    </span>
                </td>

            </tr>

        `).join("");

}

document
    .getElementById("reset")
    .addEventListener("click", () => {

        render(initial);

    });

render(initial);
