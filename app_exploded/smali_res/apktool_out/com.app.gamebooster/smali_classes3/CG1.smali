.class public final LCG1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LCG1$a;
    }
.end annotation


# static fields
.field public static final f:LCG1$a;


# instance fields
.field public final a:Z

.field public final b:LDG1;

.field public final c:LEG1;

.field public final d:Ljava/lang/Integer;

.field public final e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LCG1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LCG1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, LCG1;->f:LCG1$a;

    return-void
.end method

.method private constructor <init>(ZLDG1;LEG1;Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, LCG1;->a:Z

    .line 4
    iput-object p2, p0, LCG1;->b:LDG1;

    .line 5
    iput-object p3, p0, LCG1;->c:LEG1;

    .line 6
    iput-object p4, p0, LCG1;->d:Ljava/lang/Integer;

    .line 7
    iput-object p5, p0, LCG1;->e:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(ZLDG1;LEG1;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LCG1;-><init>(ZLDG1;LEG1;Ljava/lang/Integer;Ljava/lang/String;)V

    return-void
.end method
