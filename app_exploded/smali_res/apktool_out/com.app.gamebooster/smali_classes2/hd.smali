.class public final Lhd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lmf2;

.field public final b:Ljava/lang/Object;

.field public final c:J

.field public final d:Lte0;

.field public final e:LOl1;

.field public f:Lpd;

.field public g:J

.field public h:J

.field public final i:LOl1;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lmf2;Lpd;JLjava/lang/Object;JLte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lhd;->a:Lmf2;

    iput-object p6, p0, Lhd;->b:Ljava/lang/Object;

    iput-wide p7, p0, Lhd;->c:J

    iput-object p9, p0, Lhd;->d:Lte0;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lhd;->e:LOl1;

    invoke-static {p3}, LYI;->f(Lpd;)Lpd;

    move-result-object p1

    iput-object p1, p0, Lhd;->f:Lpd;

    iput-wide p4, p0, Lhd;->g:J

    const-wide/high16 p1, -0x8000000000000000L

    iput-wide p1, p0, Lhd;->h:J

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Lhd;->i:LOl1;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, Lhd;->i:LOl1;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lhd;->d:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    return-void
.end method
