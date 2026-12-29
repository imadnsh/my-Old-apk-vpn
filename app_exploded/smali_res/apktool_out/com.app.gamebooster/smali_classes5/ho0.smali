.class public final enum Lho0;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum a:Lho0;

.field public static final enum b:Lho0;

.field public static final synthetic c:[Lho0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lho0;

    const-string v1, "SORT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lho0;->a:Lho0;

    new-instance v1, Lho0;

    const-string v2, "SEARCH"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lho0;->b:Lho0;

    filled-new-array {v0, v1}, [Lho0;

    move-result-object v0

    sput-object v0, Lho0;->c:[Lho0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lho0;
    .locals 1

    const-class v0, Lho0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lho0;

    return-object p0
.end method

.method public static values()[Lho0;
    .locals 1

    sget-object v0, Lho0;->c:[Lho0;

    invoke-virtual {v0}, [Lho0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lho0;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const-string v0, "search"

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_1
    const-string v0, "sort"

    return-object v0
.end method
