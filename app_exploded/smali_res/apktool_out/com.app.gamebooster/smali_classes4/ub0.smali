.class public final synthetic Lub0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKe0;


# instance fields
.field public final synthetic a:Lwb0;


# direct methods
.method public synthetic constructor <init>(Lwb0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lub0;->a:Lwb0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v11

    move-object/from16 v0, p2

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v12

    move-object/from16 v0, p3

    check-cast v0, Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    move-object/from16 v0, p4

    check-cast v0, Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v5

    move-object/from16 v0, p5

    check-cast v0, Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v7

    move-object/from16 v0, p6

    check-cast v0, Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    move-object/from16 v0, p0

    iget-object v1, v0, Lub0;->a:Lwb0;

    iget-object v2, v1, Lwb0;->e:Ljava/lang/Object;

    check-cast v2, Landroid/widget/EditText;

    iget-object v13, v1, Lwb0;->c:Ljava/lang/Object;

    check-cast v13, LcZ;

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lwb0;->c()V

    iget-object v14, v1, Lwb0;->d:Ljava/lang/Object;

    check-cast v14, LS92;

    invoke-virtual {v13}, Landroid/view/View;->getId()I

    move-result v15

    new-instance v0, Lsb0;

    iget v1, v1, Lwb0;->a:I

    invoke-virtual {v13}, Landroid/view/View;->getId()I

    move-result v13

    invoke-virtual {v2}, Landroid/view/View;->getId()I

    move-result v2

    move/from16 v16, v1

    new-instance v1, Lxb0;

    move-object/from16 p1, v14

    move/from16 v14, v16

    invoke-direct/range {v1 .. v12}, Lxb0;-><init>(IDDDDII)V

    const/4 v2, 0x1

    invoke-direct {v0, v14, v13, v2, v1}, Lsb0;-><init>(IIILjava/lang/Object;)V

    move-object/from16 v14, p1

    invoke-static {v14, v15, v0}, LT92;->a(LS92;ILd20;)V

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
