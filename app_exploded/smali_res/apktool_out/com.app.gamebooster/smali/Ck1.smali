.class public final synthetic LCk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:LXk1;

.field public final synthetic b:Lh11;

.field public final synthetic c:Ltk1;

.field public final synthetic d:Lwk1;

.field public final synthetic e:I

.field public final synthetic f:F

.field public final synthetic g:LCn;

.field public final synthetic h:LGW1;

.field public final synthetic i:Z

.field public final synthetic j:Ls71;

.field public final synthetic k:LMW1;

.field public final synthetic l:Ls9;

.field public final synthetic m:LwB;

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(LXk1;Lh11;Ltk1;Lwk1;IFLCn;LGW1;ZLs71;LMW1;Ls9;LwB;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCk1;->a:LXk1;

    iput-object p2, p0, LCk1;->b:Lh11;

    iput-object p3, p0, LCk1;->c:Ltk1;

    iput-object p4, p0, LCk1;->d:Lwk1;

    iput p5, p0, LCk1;->e:I

    iput p6, p0, LCk1;->f:F

    iput-object p7, p0, LCk1;->g:LCn;

    iput-object p8, p0, LCk1;->h:LGW1;

    iput-boolean p9, p0, LCk1;->i:Z

    iput-object p10, p0, LCk1;->j:Ls71;

    iput-object p11, p0, LCk1;->k:LMW1;

    iput-object p12, p0, LCk1;->l:Ls9;

    iput-object p13, p0, LCk1;->m:LwB;

    iput p14, p0, LCk1;->n:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v14, p1

    check-cast v14, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v0, LCk1;->n:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v15

    iget-object v1, v0, LCk1;->a:LXk1;

    iget-object v2, v0, LCk1;->b:Lh11;

    iget-object v3, v0, LCk1;->c:Ltk1;

    iget-object v4, v0, LCk1;->d:Lwk1;

    iget v5, v0, LCk1;->e:I

    iget v6, v0, LCk1;->f:F

    iget-object v7, v0, LCk1;->g:LCn;

    iget-object v8, v0, LCk1;->h:LGW1;

    iget-boolean v9, v0, LCk1;->i:Z

    iget-object v10, v0, LCk1;->j:Ls71;

    iget-object v11, v0, LCk1;->k:LMW1;

    iget-object v12, v0, LCk1;->l:Ls9;

    iget-object v13, v0, LCk1;->m:LwB;

    invoke-static/range {v1 .. v15}, Lbv2;->a(LXk1;Lh11;Ltk1;Lwk1;IFLCn;LGW1;ZLs71;LMW1;Ls9;LwB;LXB;I)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
