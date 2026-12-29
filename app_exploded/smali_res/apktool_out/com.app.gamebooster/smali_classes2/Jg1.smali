.class public final enum LJg1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LJg1;

.field public static final enum b:LJg1;

.field public static final enum c:LJg1;

.field public static final synthetic d:[LJg1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LJg1;

    const-string v1, "PORTRAIT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LJg1;->a:LJg1;

    new-instance v1, LJg1;

    const-string v2, "LANDSCAPE"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LJg1;->b:LJg1;

    new-instance v2, LJg1;

    const-string v3, "AUTO"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LJg1;->c:LJg1;

    filled-new-array {v0, v1, v2}, [LJg1;

    move-result-object v0

    sput-object v0, LJg1;->d:[LJg1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LJg1;
    .locals 1

    const-class v0, LJg1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LJg1;

    return-object p0
.end method

.method public static values()[LJg1;
    .locals 1

    sget-object v0, LJg1;->d:[LJg1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LJg1;

    return-object v0
.end method
