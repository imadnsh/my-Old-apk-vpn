.class public abstract enum LZG1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:LYG1;

.field public static final enum b:LXG1;

.field public static final synthetic c:[LZG1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LYG1;

    invoke-direct {v0}, LYG1;-><init>()V

    sput-object v0, LZG1;->a:LYG1;

    new-instance v1, LXG1;

    invoke-direct {v1}, LXG1;-><init>()V

    sput-object v1, LZG1;->b:LXG1;

    const/4 v2, 0x2

    new-array v2, v2, [LZG1;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x1

    aput-object v1, v2, v0

    sput-object v2, LZG1;->c:[LZG1;

    invoke-static {v2}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LZG1;
    .locals 1

    const-class v0, LZG1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LZG1;

    return-object p0
.end method

.method public static values()[LZG1;
    .locals 1

    sget-object v0, LZG1;->c:[LZG1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LZG1;

    return-object v0
.end method


# virtual methods
.method public abstract a(Ljava/lang/String;)Ljava/lang/String;
.end method
