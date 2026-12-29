.class public final synthetic Lsi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:Ljj1;

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:I

.field public final synthetic g:F

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:F

.field public final synthetic j:Lte0;

.field public final synthetic k:Lkotlin/jvm/functions/Function2;

.field public final synthetic l:Lte0;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lh11;Ljj1;Ljava/util/ArrayList;ZZIFLjava/lang/String;FLte0;Lkotlin/jvm/functions/Function2;Lte0;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsi1;->a:Lh11;

    iput-object p2, p0, Lsi1;->b:Ljj1;

    iput-object p3, p0, Lsi1;->c:Ljava/util/ArrayList;

    iput-boolean p4, p0, Lsi1;->d:Z

    iput-boolean p5, p0, Lsi1;->e:Z

    iput p6, p0, Lsi1;->f:I

    iput p7, p0, Lsi1;->g:F

    iput-object p8, p0, Lsi1;->h:Ljava/lang/String;

    iput p9, p0, Lsi1;->i:F

    iput-object p10, p0, Lsi1;->j:Lte0;

    iput-object p11, p0, Lsi1;->k:Lkotlin/jvm/functions/Function2;

    iput-object p12, p0, Lsi1;->l:Lte0;

    iput p14, p0, Lsi1;->m:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v13, p1

    check-cast v13, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0xc01

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v14

    iget-object v1, v0, Lsi1;->a:Lh11;

    iget-object v2, v0, Lsi1;->b:Ljj1;

    iget-object v3, v0, Lsi1;->c:Ljava/util/ArrayList;

    iget-boolean v4, v0, Lsi1;->d:Z

    iget-boolean v5, v0, Lsi1;->e:Z

    iget v6, v0, Lsi1;->f:I

    iget v7, v0, Lsi1;->g:F

    iget-object v8, v0, Lsi1;->h:Ljava/lang/String;

    iget v9, v0, Lsi1;->i:F

    iget-object v10, v0, Lsi1;->j:Lte0;

    iget-object v11, v0, Lsi1;->k:Lkotlin/jvm/functions/Function2;

    iget-object v12, v0, Lsi1;->l:Lte0;

    iget v15, v0, Lsi1;->m:I

    invoke-static/range {v1 .. v15}, LFB1;->I(Lh11;Ljj1;Ljava/util/ArrayList;ZZIFLjava/lang/String;FLte0;Lkotlin/jvm/functions/Function2;Lte0;LXB;II)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
