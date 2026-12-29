.class public final synthetic LmB0;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements LHe0;


# static fields
.field public static final b:LmB0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LmB0;

    const-string v4, "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"

    const/4 v5, 0x0

    const/4 v1, 0x3

    const-class v2, LnB0;

    const-string v3, "onAwaitInternalProcessResFunc"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LmB0;->b:LmB0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LnB0;

    sget-object p2, LnB0;->a:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of p1, p3, LUA;

    if-nez p1, :cond_0

    return-object p3

    :cond_0
    check-cast p3, LUA;

    iget-object p1, p3, LUA;->a:Ljava/lang/Throwable;

    throw p1
.end method
