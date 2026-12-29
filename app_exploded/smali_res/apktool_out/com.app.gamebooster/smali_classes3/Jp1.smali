.class public final LJp1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:Ljava/util/HashMap;

.field public final f:Ljava/util/HashMap;

.field public final g:Ljava/util/HashMap;

.field public final h:Ljava/util/HashMap;

.field public final i:Ljava/util/HashSet;


# direct methods
.method public constructor <init>(IIIILjava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashSet;)V
    .locals 1

    const-string v0, "hoveringPointerIds"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LJp1;->a:I

    iput p2, p0, LJp1;->b:I

    iput p3, p0, LJp1;->c:I

    iput p4, p0, LJp1;->d:I

    iput-object p5, p0, LJp1;->e:Ljava/util/HashMap;

    iput-object p6, p0, LJp1;->f:Ljava/util/HashMap;

    iput-object p7, p0, LJp1;->g:Ljava/util/HashMap;

    iput-object p8, p0, LJp1;->h:Ljava/util/HashMap;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1, p9}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iput-object p1, p0, LJp1;->i:Ljava/util/HashSet;

    return-void
.end method
