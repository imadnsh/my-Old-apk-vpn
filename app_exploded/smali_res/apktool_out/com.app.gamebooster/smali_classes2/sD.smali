.class public final LsD;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/concurrent/ExecutorService;

.field public final b:Ljava/util/concurrent/ExecutorService;

.field public final c:Ltd1;

.field public final d:Lyv2;

.field public final e:Lbz2;

.field public final f:LO5;

.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:I


# direct methods
.method public constructor <init>(Lbz2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    invoke-static {p1}, Lfk0;->h(Z)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    iput-object p1, p0, LsD;->a:Ljava/util/concurrent/ExecutorService;

    const/4 p1, 0x1

    invoke-static {p1}, Lfk0;->h(Z)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    iput-object p1, p0, LsD;->b:Ljava/util/concurrent/ExecutorService;

    new-instance p1, Ltd1;

    const/4 v0, 0x7

    invoke-direct {p1, v0}, Ltd1;-><init>(I)V

    iput-object p1, p0, LsD;->c:Ltd1;

    sget-object p1, Lzv2;->a:Ljava/lang/String;

    new-instance p1, Lyv2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsD;->d:Lyv2;

    sget-object p1, Lbz2;->h:Lbz2;

    iput-object p1, p0, LsD;->e:Lbz2;

    new-instance p1, LO5;

    const/16 v0, 0xd

    invoke-direct {p1, v0}, LO5;-><init>(I)V

    iput-object p1, p0, LsD;->f:LO5;

    const/4 p1, 0x4

    iput p1, p0, LsD;->g:I

    const p1, 0x7fffffff

    iput p1, p0, LsD;->h:I

    const/16 p1, 0x14

    iput p1, p0, LsD;->j:I

    const/16 p1, 0x8

    iput p1, p0, LsD;->i:I

    return-void
.end method
