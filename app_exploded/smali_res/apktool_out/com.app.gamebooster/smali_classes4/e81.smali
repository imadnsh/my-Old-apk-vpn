.class public final Le81;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LT41;

.field public static final b:Ljava/util/concurrent/atomic/AtomicReference;

.field public static final c:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LT41;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, LT41;-><init>(I)V

    sput-object v0, Le81;->a:LT41;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Le81;->b:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    sput-object v0, Le81;->c:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method

.method public static final a(Lg81;Ljava/lang/String;)LSn1;
    .locals 13

    if-eqz p0, :cond_0

    new-instance v0, LSn1;

    iget-wide v1, p0, Lg81;->a:D

    const/4 v9, 0x1

    iget-object v11, p0, Lg81;->c:Ljava/lang/String;

    const-wide/16 v3, 0x0

    move-wide v5, v1

    move-wide v7, v1

    move-object v10, p1

    invoke-direct/range {v0 .. v11}, LSn1;-><init>(DDDDILjava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_0
    move-object v10, p1

    new-instance v1, LSn1;

    move-object v11, v10

    const/4 v10, 0x0

    const-string v12, "NONE"

    const-wide/16 v2, 0x0

    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    invoke-direct/range {v1 .. v12}, LSn1;-><init>(DDDDILjava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method
