.class public final LX40;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic b:I


# instance fields
.field public final a:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LX40;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LX40;-><init>(I)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LX40;->a:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    iput-object p1, p0, LX40;->a:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final a(LRf0;)V
    .locals 3

    new-instance v0, LU40;

    iget-object v1, p1, LRf0;->a:LD1;

    iget-object v2, p1, LRf0;->d:LPf0;

    iget v2, v2, LPf0;->a:I

    invoke-direct {v0, v1, v2}, LU40;-><init>(Ljava/lang/Object;I)V

    iget-object v1, p0, LX40;->a:Ljava/util/Map;

    invoke-interface {v1, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
