.class public final Lq70;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Ljava/util/LinkedHashSet;

.field public static final e:Ljava/lang/Object;


# instance fields
.field public final a:LKQ1;

.field public final b:Lkotlin/jvm/functions/Function1;

.field public final c:Lte0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    sput-object v0, Lq70;->d:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lq70;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LKQ1;Lte0;)V
    .locals 2

    sget-object v0, LqL;->v:LqL;

    const-string v1, "serializer"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq70;->a:LKQ1;

    iput-object v0, p0, Lq70;->b:Lkotlin/jvm/functions/Function1;

    iput-object p2, p0, Lq70;->c:Lte0;

    return-void
.end method
