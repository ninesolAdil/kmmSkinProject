package com.example.kmmapplication.domain.appModels


enum class ProductMainTabs{
    Owned,
    Saved,
    Browse,
    Scanned

}


enum class ProductSubTabs(val title:String){
    All("All"),
    Ampoule("Ampoule"),
    ClayMask("Clay mask"),
    Cleanser("Cleanser"),
    Essence("Essence"),
    Exfoliator("Exfoliator"),
    EyeCream("Eye cream"),
    FaceOil("Face oil"),
    FaceMist("Face mist"),
    LipBalm("Lip balm"),
    MakeupRemover("Makeup remover"),
    Moisturizer("Moisturizer"),
    NeckCream("Neck cream"),
    NightCream("Night cream"),
    Nivea("Nivea"),
    PeelPads("Peel pads"),
    Serum("Serum"),
    SheetMask("Sheet mask"),
    SleepingPack("Sleeping pack"),
    SpotTreatment("Spot treatment"),
    Sunscreen("Sunscreen"),
    Toner("Toner")

}