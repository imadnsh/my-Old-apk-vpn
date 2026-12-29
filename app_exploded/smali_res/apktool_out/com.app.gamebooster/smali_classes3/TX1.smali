.class public final LTX1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:Lza;

.field public static final f:Lza;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lza;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, Lza;-><init>(I)V

    sput-object v0, LTX1;->e:Lza;

    new-instance v0, Lza;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, Lza;-><init>(I)V

    sput-object v0, LTX1;->f:Lza;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LTX1;->a:I

    iput p3, p0, LTX1;->b:I

    iput-object p2, p0, LTX1;->c:Ljava/lang/String;

    iput-object p4, p0, LTX1;->d:Ljava/lang/String;

    return-void
.end method
