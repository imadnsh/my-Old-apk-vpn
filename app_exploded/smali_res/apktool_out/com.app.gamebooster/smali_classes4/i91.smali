.class public final Li91;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Lk91;

.field public final synthetic j:Lg11;

.field public final synthetic k:Lg91;

.field public final synthetic l:J

.field public final synthetic m:Lkk0;

.field public final synthetic n:I

.field public final synthetic o:Z

.field public final synthetic p:F

.field public final synthetic q:Z


# direct methods
.method public constructor <init>(Lk91;Lg11;Lg91;JLkk0;IZFZ)V
    .locals 0

    iput-object p1, p0, Li91;->i:Lk91;

    iput-object p2, p0, Li91;->j:Lg11;

    iput-object p3, p0, Li91;->k:Lg91;

    iput-wide p4, p0, Li91;->l:J

    iput-object p6, p0, Li91;->m:Lkk0;

    iput p7, p0, Li91;->n:I

    iput-boolean p8, p0, Li91;->o:Z

    iput p9, p0, Li91;->p:F

    iput-boolean p10, p0, Li91;->q:Z

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    iget-object v0, p0, Li91;->k:Lg91;

    invoke-interface {v0}, Lg91;->c()I

    move-result v0

    iget-object v1, p0, Li91;->j:Lg11;

    invoke-static {v1, v0}, LsC2;->e(LJQ;I)Lg11;

    move-result-object v3

    iget v10, p0, Li91;->p:F

    iget-boolean v11, p0, Li91;->q:Z

    iget-object v2, p0, Li91;->i:Lk91;

    iget-object v4, p0, Li91;->k:Lg91;

    iget-wide v5, p0, Li91;->l:J

    iget-object v7, p0, Li91;->m:Lkk0;

    iget v8, p0, Li91;->n:I

    iget-boolean v9, p0, Li91;->o:Z

    invoke-virtual/range {v2 .. v11}, Lk91;->i1(Lg11;Lg91;JLkk0;IZFZ)V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
