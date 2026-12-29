.class public final Ldv0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld02;


# instance fields
.field public a:Ljava/lang/Number;

.field public b:Ljava/lang/Number;

.field public final c:Lnf2;

.field public final d:LOl1;

.field public e:Lj62;

.field public f:Z

.field public g:Z

.field public h:J

.field public final synthetic i:Lgv0;


# direct methods
.method public constructor <init>(Lgv0;Ljava/lang/Number;Ljava/lang/Number;Lnf2;Lcv0;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldv0;->i:Lgv0;

    iput-object p2, p0, Ldv0;->a:Ljava/lang/Number;

    iput-object p3, p0, Ldv0;->b:Ljava/lang/Number;

    iput-object p4, p0, Ldv0;->c:Lnf2;

    invoke-static {p2}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, Ldv0;->d:LOl1;

    new-instance v0, Lj62;

    iget-object v3, p0, Ldv0;->a:Ljava/lang/Number;

    iget-object v4, p0, Ldv0;->b:Ljava/lang/Number;

    const/4 v5, 0x0

    move-object v2, p4

    move-object v1, p5

    invoke-direct/range {v0 .. v5}, Lj62;-><init>(Lid;Lmf2;Ljava/lang/Object;Ljava/lang/Object;Lpd;)V

    iput-object v0, p0, Ldv0;->e:Lj62;

    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Ldv0;->d:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
