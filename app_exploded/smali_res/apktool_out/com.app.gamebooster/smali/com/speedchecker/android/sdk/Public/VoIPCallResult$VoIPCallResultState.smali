.class public final enum Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/speedchecker/android/sdk/Public/VoIPCallResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "VoIPCallResultState"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

.field public static final enum ERROR:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

.field public static final enum OK:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

.field public static final enum TIMEOUT:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;


# direct methods
.method private static synthetic $values()[Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;
    .locals 3

    sget-object v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->OK:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    sget-object v1, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->ERROR:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    sget-object v2, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->TIMEOUT:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    filled-new-array {v0, v1, v2}, [Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    const-string v1, "OK"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->OK:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    new-instance v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    const-string v1, "ERROR"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->ERROR:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    new-instance v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    const-string v1, "TIMEOUT"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->TIMEOUT:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    invoke-static {}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->$values()[Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    move-result-object v0

    sput-object v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->$VALUES:[Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;
    .locals 1

    const-class v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    return-object p0
.end method

.method public static values()[Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;
    .locals 1

    sget-object v0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->$VALUES:[Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    invoke-virtual {v0}, [Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    return-object v0
.end method
