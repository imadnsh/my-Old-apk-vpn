.class public final enum LU10;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LU10;

.field public static final enum c:LU10;

.field public static final synthetic d:[LU10;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LU10;

    const-string v1, "JS"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, LU10;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LU10;->b:LU10;

    new-instance v1, LU10;

    const/4 v2, 0x1

    const-string v3, "Native"

    const-string v4, "NATIVE"

    invoke-direct {v1, v4, v2, v3}, LU10;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LU10;->c:LU10;

    filled-new-array {v0, v1}, [LU10;

    move-result-object v0

    sput-object v0, LU10;->d:[LU10;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LU10;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LU10;
    .locals 1

    const-class v0, LU10;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LU10;

    return-object p0
.end method

.method public static values()[LU10;
    .locals 1

    sget-object v0, LU10;->d:[LU10;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LU10;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LU10;->a:Ljava/lang/String;

    return-object v0
.end method
