.class public final Lh41;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicReference;

.field public final b:Lj41;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lh41;->a:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Lj41;

    invoke-direct {v0}, Lj41;-><init>()V

    iput-object v0, p0, Lh41;->b:Lj41;

    return-void
.end method

.method public static a(Lh41;Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;
    .locals 2

    sget-object v0, La41;->a:La41;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Le41;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Le41;-><init>(Lh41;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v0, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
