.class public abstract enum Lfc2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lbc2;

.field public static final enum b:Lcc2;

.field public static final synthetic c:[Lfc2;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lbc2;

    invoke-direct {v0}, Lbc2;-><init>()V

    sput-object v0, Lfc2;->a:Lbc2;

    new-instance v1, Lcc2;

    invoke-direct {v1}, Lcc2;-><init>()V

    sput-object v1, Lfc2;->b:Lcc2;

    new-instance v2, Ldc2;

    invoke-direct {v2}, Ldc2;-><init>()V

    new-instance v3, Lec2;

    invoke-direct {v3}, Lec2;-><init>()V

    const/4 v4, 0x4

    new-array v4, v4, [Lfc2;

    const/4 v5, 0x0

    aput-object v0, v4, v5

    const/4 v0, 0x1

    aput-object v1, v4, v0

    const/4 v0, 0x2

    aput-object v2, v4, v0

    const/4 v0, 0x3

    aput-object v3, v4, v0

    sput-object v4, Lfc2;->c:[Lfc2;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lfc2;
    .locals 1

    const-class v0, Lfc2;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lfc2;

    return-object p0
.end method

.method public static values()[Lfc2;
    .locals 1

    sget-object v0, Lfc2;->c:[Lfc2;

    invoke-virtual {v0}, [Lfc2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lfc2;

    return-object v0
.end method


# virtual methods
.method public abstract a(LpC0;)Ljava/lang/Number;
.end method
