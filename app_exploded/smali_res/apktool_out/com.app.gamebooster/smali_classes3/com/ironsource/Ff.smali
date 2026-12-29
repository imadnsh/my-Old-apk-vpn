.class public final enum Lcom/ironsource/Ff;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/ironsource/Ff;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum a:Lcom/ironsource/Ff;

.field public static final enum b:Lcom/ironsource/Ff;

.field private static final synthetic c:[Lcom/ironsource/Ff;

.field private static final synthetic d:Lkotlin/enums/EnumEntries;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/ironsource/Ff;

    const-string v1, "FullHistory"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/ironsource/Ff;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/ironsource/Ff;->a:Lcom/ironsource/Ff;

    new-instance v0, Lcom/ironsource/Ff;

    const-string v1, "CurrentlyLoadedAds"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/ironsource/Ff;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/ironsource/Ff;->b:Lcom/ironsource/Ff;

    invoke-static {}, Lcom/ironsource/Ff;->a()[Lcom/ironsource/Ff;

    move-result-object v0

    sput-object v0, Lcom/ironsource/Ff;->c:[Lcom/ironsource/Ff;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lcom/ironsource/Ff;->d:Lkotlin/enums/EnumEntries;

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

.method private static final synthetic a()[Lcom/ironsource/Ff;
    .locals 2

    sget-object v0, Lcom/ironsource/Ff;->a:Lcom/ironsource/Ff;

    sget-object v1, Lcom/ironsource/Ff;->b:Lcom/ironsource/Ff;

    filled-new-array {v0, v1}, [Lcom/ironsource/Ff;

    move-result-object v0

    return-object v0
.end method

.method public static b()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries;"
        }
    .end annotation

    sget-object v0, Lcom/ironsource/Ff;->d:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/ironsource/Ff;
    .locals 1

    const-class v0, Lcom/ironsource/Ff;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/ironsource/Ff;

    return-object p0
.end method

.method public static values()[Lcom/ironsource/Ff;
    .locals 1

    sget-object v0, Lcom/ironsource/Ff;->c:[Lcom/ironsource/Ff;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/ironsource/Ff;

    return-object v0
.end method
