.class public abstract LE;
.super Lol2;
.source "SourceFile"


# instance fields
.field public final b:LC;

.field public final c:Ljava/util/concurrent/locks/ReentrantLock;


# direct methods
.method public constructor <init>(ILA;)V
    .locals 1

    invoke-direct {p0, p1}, Lol2;-><init>(I)V

    new-instance p1, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    iput-object p1, p0, LE;->c:Ljava/util/concurrent/locks/ReentrantLock;

    iget-object p1, p2, LA;->b:Ljava/lang/Object;

    check-cast p1, LC;

    if-nez p1, :cond_0

    new-instance p1, LD;

    new-instance v0, LtP;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p1, v0}, LD;-><init>(LtP;)V

    iput-object p1, p2, LA;->b:Ljava/lang/Object;

    :cond_0
    iget-object p1, p2, LA;->b:Ljava/lang/Object;

    check-cast p1, LC;

    iput-object p1, p0, LE;->b:LC;

    return-void
.end method
