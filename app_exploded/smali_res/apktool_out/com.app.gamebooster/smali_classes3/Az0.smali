.class public final enum LAz0;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# static fields
.field public static final enum a:LAz0;

.field public static final synthetic b:[LAz0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LAz0;

    const-string v1, "INSTANCE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, LAz0;->a:LAz0;

    filled-new-array {v0}, [LAz0;

    move-result-object v0

    sput-object v0, LAz0;->b:[LAz0;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LAz0;
    .locals 1

    const-class v0, LAz0;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LAz0;

    return-object p0
.end method

.method public static values()[LAz0;
    .locals 1

    sget-object v0, LAz0;->b:[LAz0;

    invoke-virtual {v0}, [LAz0;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LAz0;

    return-object v0
.end method


# virtual methods
.method public final hasNext()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 1

    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final remove()V
    .locals 2

    const/4 v0, 0x0

    const-string v1, "no calls to next() since the last call to remove()"

    invoke-static {v0, v1}, LCg2;->D(ZLjava/lang/String;)V

    return-void
.end method
