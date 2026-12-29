.class public final Lix;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Ljava/util/Set;


# instance fields
.field public final a:LMR;

.field public final b:LwR0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, LFZ1;->c:LSc0;

    invoke-virtual {v0}, LSc0;->g()LRc0;

    move-result-object v0

    new-instance v1, Lkx;

    invoke-virtual {v0}, LRc0;->b()LRc0;

    move-result-object v2

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->f()Lo41;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lkx;-><init>(LRc0;Lo41;)V

    invoke-static {v1}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lix;->c:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(LMR;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lix;->a:LMR;

    iget-object p1, p1, LMR;->a:Ljava/lang/Object;

    check-cast p1, LyR0;

    new-instance v0, LH;

    const/16 v1, 0x9

    invoke-direct {v0, p0, v1}, LH;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, Lix;->b:LwR0;

    return-void
.end method


# virtual methods
.method public final a(Lkx;LZw;)Ldx;
    .locals 1

    const-string v0, "classId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lhx;

    invoke-direct {v0, p1, p2}, Lhx;-><init>(Lkx;LZw;)V

    iget-object p1, p0, Lix;->b:LwR0;

    invoke-virtual {p1, v0}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ldx;

    return-object p1
.end method
