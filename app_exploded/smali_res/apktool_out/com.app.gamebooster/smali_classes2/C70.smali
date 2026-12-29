.class public final enum LC70;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LC70;

.field public static final enum b:LC70;

.field public static final synthetic c:[LC70;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LC70;

    const-string v1, "TOP_DOWN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LC70;->a:LC70;

    new-instance v1, LC70;

    const-string v2, "BOTTOM_UP"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LC70;->b:LC70;

    filled-new-array {v0, v1}, [LC70;

    move-result-object v0

    sput-object v0, LC70;->c:[LC70;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LC70;
    .locals 1

    const-class v0, LC70;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LC70;

    return-object p0
.end method

.method public static values()[LC70;
    .locals 1

    sget-object v0, LC70;->c:[LC70;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LC70;

    return-object v0
.end method
