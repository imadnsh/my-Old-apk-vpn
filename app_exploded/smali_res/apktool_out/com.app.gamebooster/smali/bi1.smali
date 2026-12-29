.class public final synthetic Lbi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lte0;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/Integer;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(ZLte0;ZLjava/lang/String;Ljava/lang/Integer;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lbi1;->a:Z

    iput-object p2, p0, Lbi1;->b:Lte0;

    iput-boolean p3, p0, Lbi1;->c:Z

    iput-object p4, p0, Lbi1;->d:Ljava/lang/String;

    iput-object p5, p0, Lbi1;->e:Ljava/lang/Integer;

    iput p6, p0, Lbi1;->f:I

    iput p7, p0, Lbi1;->g:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lbi1;->f:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget-boolean v0, p0, Lbi1;->a:Z

    iget-object v1, p0, Lbi1;->b:Lte0;

    iget-boolean v2, p0, Lbi1;->c:Z

    iget-object v3, p0, Lbi1;->d:Ljava/lang/String;

    iget-object v4, p0, Lbi1;->e:Ljava/lang/Integer;

    iget v7, p0, Lbi1;->g:I

    invoke-static/range {v0 .. v7}, Ls81;->g(ZLte0;ZLjava/lang/String;Ljava/lang/Integer;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
