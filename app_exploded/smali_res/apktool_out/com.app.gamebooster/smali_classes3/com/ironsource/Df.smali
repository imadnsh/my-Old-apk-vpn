.class public final enum Lcom/ironsource/Df;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/ironsource/Df;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lcom/ironsource/Df;

.field public static final enum c:Lcom/ironsource/Df;

.field public static final enum d:Lcom/ironsource/Df;

.field public static final enum e:Lcom/ironsource/Df;

.field public static final enum f:Lcom/ironsource/Df;

.field private static final synthetic g:[Lcom/ironsource/Df;

.field private static final synthetic h:Lkotlin/enums/EnumEntries;


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/ironsource/Df;

    const-string v1, "LoadSuccess"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lcom/ironsource/Df;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/Df;->b:Lcom/ironsource/Df;

    new-instance v0, Lcom/ironsource/Df;

    const-string v1, "ShowSuccess"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, Lcom/ironsource/Df;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/Df;->c:Lcom/ironsource/Df;

    new-instance v0, Lcom/ironsource/Df;

    const-string v1, "ShowFailed"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2, v2}, Lcom/ironsource/Df;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/Df;->d:Lcom/ironsource/Df;

    new-instance v0, Lcom/ironsource/Df;

    const-string v1, "Destroyed"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2, v2}, Lcom/ironsource/Df;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/Df;->e:Lcom/ironsource/Df;

    new-instance v0, Lcom/ironsource/Df;

    const/4 v1, 0x4

    const/4 v2, -0x1

    const-string v3, "LoadRequest"

    invoke-direct {v0, v3, v1, v2}, Lcom/ironsource/Df;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/ironsource/Df;->f:Lcom/ironsource/Df;

    invoke-static {}, Lcom/ironsource/Df;->a()[Lcom/ironsource/Df;

    move-result-object v0

    sput-object v0, Lcom/ironsource/Df;->g:[Lcom/ironsource/Df;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-result-object v0

    sput-object v0, Lcom/ironsource/Df;->h:Lkotlin/enums/EnumEntries;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lcom/ironsource/Df;->a:I

    return-void
.end method

.method private static final synthetic a()[Lcom/ironsource/Df;
    .locals 5

    sget-object v0, Lcom/ironsource/Df;->b:Lcom/ironsource/Df;

    sget-object v1, Lcom/ironsource/Df;->c:Lcom/ironsource/Df;

    sget-object v2, Lcom/ironsource/Df;->d:Lcom/ironsource/Df;

    sget-object v3, Lcom/ironsource/Df;->e:Lcom/ironsource/Df;

    sget-object v4, Lcom/ironsource/Df;->f:Lcom/ironsource/Df;

    filled-new-array {v0, v1, v2, v3, v4}, [Lcom/ironsource/Df;

    move-result-object v0

    return-object v0
.end method

.method public static c()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries;"
        }
    .end annotation

    sget-object v0, Lcom/ironsource/Df;->h:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/ironsource/Df;
    .locals 1

    const-class v0, Lcom/ironsource/Df;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/ironsource/Df;

    return-object p0
.end method

.method public static values()[Lcom/ironsource/Df;
    .locals 1

    sget-object v0, Lcom/ironsource/Df;->g:[Lcom/ironsource/Df;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/ironsource/Df;

    return-object v0
.end method


# virtual methods
.method public final b()I
    .locals 1

    iget v0, p0, Lcom/ironsource/Df;->a:I

    return v0
.end method
