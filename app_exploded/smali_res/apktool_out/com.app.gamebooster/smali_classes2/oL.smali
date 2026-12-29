.class public final LoL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Z

.field public final synthetic j:Lte0;

.field public final synthetic k:Z

.field public final synthetic l:Z

.field public final synthetic m:Z

.field public final synthetic n:Ljava/lang/String;

.field public final synthetic o:LTK;

.field public final synthetic p:LwB;


# direct methods
.method public constructor <init>(ZLte0;ZZZLjava/lang/String;LTK;LwB;I)V
    .locals 0

    iput-boolean p1, p0, LoL;->i:Z

    iput-object p2, p0, LoL;->j:Lte0;

    iput-boolean p3, p0, LoL;->k:Z

    iput-boolean p4, p0, LoL;->l:Z

    iput-boolean p5, p0, LoL;->m:Z

    iput-object p6, p0, LoL;->n:Ljava/lang/String;

    iput-object p7, p0, LoL;->o:LTK;

    iput-object p8, p0, LoL;->p:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v8, p1

    check-cast v8, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    const p1, 0x30000007

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v9

    iget-boolean v0, p0, LoL;->i:Z

    iget-object v1, p0, LoL;->j:Lte0;

    iget-boolean v2, p0, LoL;->k:Z

    iget-boolean v3, p0, LoL;->l:Z

    iget-boolean v4, p0, LoL;->m:Z

    iget-object v5, p0, LoL;->n:Ljava/lang/String;

    iget-object v6, p0, LoL;->o:LTK;

    iget-object v7, p0, LoL;->p:LwB;

    invoke-static/range {v0 .. v9}, LNL;->d(ZLte0;ZZZLjava/lang/String;LTK;LwB;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
