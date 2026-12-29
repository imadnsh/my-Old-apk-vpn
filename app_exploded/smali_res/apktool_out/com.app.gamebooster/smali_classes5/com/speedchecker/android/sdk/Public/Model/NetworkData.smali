.class public Lcom/speedchecker/android/sdk/Public/Model/NetworkData;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public BSSID:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "BSSID"
    .end annotation
.end field

.field public Capabilities:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "Capabilities"
    .end annotation
.end field

.field public ConnectionTypeID:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "ConnectionTypeID"
    .end annotation
.end field

.field public Frequency:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "Frequency"
    .end annotation
.end field

.field public IsUserConnected:Z
    .annotation runtime LJQ1;
        value = "IsUserConnected"
    .end annotation
.end field

.field public ProviderName:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "ProviderName"
    .end annotation
.end field

.field public SSID:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "SSID"
    .end annotation
.end field

.field public SignalStrength:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "SignalStrength"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->IsUserConnected:Z

    return-void
.end method
